void main(){
    ArrayList<Newspaper> newspapers = new ArrayList<>();

    Subject subject = new Subject();

    FreeUser freeUser = new FreeUser();
    PaidUser paidUser = new PaidUser();

    subject.registerObserver(freeUser);
    subject.registerObserver(paidUser);

    newspapers.add(new Newspaper("Here's five simple tricks the IRS will hate you for knowing", 1));
    newspapers.add(new Newspaper("Thank you for subscribing to our premium newsletter!", 1));
    newspapers.add(new Newspaper("Please pay us...", 0));
    newspapers.add(new Newspaper("SUBSCRIBE TO OUR PREMIUM CONTENT NOW!", 0));


    for (Newspaper newspaper : newspapers) {
        subject.notifyObservers(newspaper);
    }


    System.out.println("Broke Newsletters:");
    freeUser.newspapers.forEach(n -> System.out.printf("Newspaper data: %s%n", n.getArticle()));

    System.out.println("\n\nGood Newsletters:");
    paidUser.newspapers.forEach(n -> System.out.printf("Newspaper data: %s%n", n.getArticle()));
}